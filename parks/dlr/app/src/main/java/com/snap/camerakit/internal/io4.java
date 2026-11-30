package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class io4 extends y25 {
    public static final Logger m = Logger.getLogger(io4.class.getName());
    public final za3 g;
    public boolean h;
    public bt3 j;
    public final AtomicInteger k;
    public xi4 l;
    public final LinkedHashMap f = new LinkedHashMap();
    public final c13 i = new c13();

    public io4(za3 za3Var) {
        this.g = za3Var;
        m.log(Level.FINE, "Created");
        this.k = new AtomicInteger(new Random().nextInt());
        this.l = new v14();
    }

    @Override // com.snap.camerakit.internal.y25
    public final lg2 a(u64 u64Var) {
        try {
            this.h = true;
            mq3 mq3VarF = f(u64Var);
            if (!mq3VarF.a.f()) {
                return mq3VarF.a;
            }
            g();
            for (jb4 jb4Var : mq3VarF.b) {
                jb4Var.b.d();
                jb4Var.c = bt3.SHUTDOWN;
                m.log(Level.FINE, "Child balancer {0} deleted", jb4Var.a);
            }
            return mq3VarF.a;
        } finally {
            this.h = false;
        }
    }

    @Override // com.snap.camerakit.internal.y25
    public final void c(lg2 lg2Var) {
        if (this.j != bt3.READY) {
            this.g.c(bt3.TRANSIENT_FAILURE, new b13(wv3.a(lg2Var)));
        }
    }

    @Override // com.snap.camerakit.internal.y25
    public final void d() {
        m.log(Level.FINE, "Shutdown");
        for (jb4 jb4Var : this.f.values()) {
            jb4Var.b.d();
            jb4Var.c = bt3.SHUTDOWN;
            m.log(Level.FINE, "Child balancer {0} deleted", jb4Var.a);
        }
        this.f.clear();
    }

    public final mq3 f(u64 u64Var) {
        tn4 tn4Var;
        q12 q12Var;
        m.log(Level.FINE, "Received resolution result: {0}", u64Var);
        HashMap map = new HashMap();
        Iterator it = u64Var.a.iterator();
        while (it.hasNext()) {
            tn4 tn4Var2 = new tn4((q12) it.next());
            jb4 jb4Var = (jb4) this.f.get(tn4Var2);
            if (jb4Var != null) {
                map.put(tn4Var2, jb4Var);
            } else {
                map.put(tn4Var2, new jb4(this, tn4Var2, this.i, new b13(wv3.d)));
            }
        }
        if (map.isEmpty()) {
            lg2 lg2VarE = lg2.o.e("NameResolver returned no usable address. " + u64Var);
            c(lg2VarE);
            return new mq3(lg2VarE, null);
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (!this.f.containsKey(key)) {
                this.f.put(key, (jb4) entry.getValue());
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            ((jb4) entry2.getValue()).getClass();
            jb4 jb4Var2 = (jb4) this.f.get(entry2.getKey());
            Object key2 = entry2.getKey();
            if (key2 instanceof q12) {
                tn4Var = new tn4((q12) key2);
            } else {
                if (!(key2 instanceof tn4)) {
                    throw new IllegalArgumentException("key is wrong type");
                }
                tn4Var = (tn4) key2;
            }
            Iterator it2 = u64Var.a.iterator();
            do {
                if (!it2.hasNext()) {
                    q12Var = null;
                    break;
                }
                q12Var = (q12) it2.next();
            } while (!tn4Var.equals(new tn4(q12Var)));
            gt0.a(q12Var, key2 + " no longer present in load balancer children");
            am1 am1Var = am1.b;
            List listSingletonList = Collections.singletonList(q12Var);
            am1 am1Var2 = am1.b;
            if (!u11.c && am1Var2 == null) {
                throw new AssertionError();
            }
            ub1 ub1Var = y25.e;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(ub1Var, bool);
            for (Map.Entry entry3 : am1Var2.a.entrySet()) {
                if (!identityHashMap.containsKey(entry3.getKey())) {
                    identityHashMap.put((ub1) entry3.getKey(), entry3.getValue());
                }
            }
            u64 u64Var2 = new u64(listSingletonList, new am1(identityHashMap), null);
            jb4Var2.getClass();
            jb4Var2.b.e(u64Var2);
        }
        lg2 lg2Var = lg2.e;
        Set setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        mk2 mk2VarListIterator = u43.g(this.f.keySet()).listIterator(0);
        while (mk2VarListIterator.hasNext()) {
            Object next = mk2VarListIterator.next();
            if (!setKeySet.contains(next)) {
                arrayList.add((jb4) this.f.remove(next));
            }
        }
        return new mq3(lg2Var, arrayList);
    }

    public final void g() {
        ArrayList arrayList = new ArrayList();
        for (jb4 jb4Var : this.f.values()) {
            if (jb4Var.c == bt3.READY) {
                arrayList.add(jb4Var);
            }
        }
        if (!arrayList.isEmpty()) {
            bt3 bt3Var = bt3.READY;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((jb4) it.next()).d);
            }
            bc4 bc4Var = new bc4(arrayList2, this.k);
            if (bt3Var == this.j && bc4Var.equals(this.l)) {
                return;
            }
            this.g.c(bt3Var, bc4Var);
            this.j = bt3Var;
            this.l = bc4Var;
            return;
        }
        Iterator it2 = this.f.values().iterator();
        while (it2.hasNext()) {
            bt3 bt3Var2 = ((jb4) it2.next()).c;
            bt3 bt3Var3 = bt3.CONNECTING;
            if (bt3Var2 == bt3Var3 || bt3Var2 == bt3.IDLE) {
                v14 v14Var = new v14();
                if (bt3Var3 == this.j && v14Var.equals(this.l)) {
                    return;
                }
                this.g.c(bt3Var3, v14Var);
                this.j = bt3Var3;
                this.l = v14Var;
                return;
            }
        }
        bt3 bt3Var4 = bt3.TRANSIENT_FAILURE;
        Collection collectionValues = this.f.values();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = collectionValues.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((jb4) it3.next()).d);
        }
        bc4 bc4Var2 = new bc4(arrayList3, this.k);
        if (bt3Var4 == this.j && bc4Var2.equals(this.l)) {
            return;
        }
        this.g.c(bt3Var4, bc4Var2);
        this.j = bt3Var4;
        this.l = bc4Var2;
    }
}
