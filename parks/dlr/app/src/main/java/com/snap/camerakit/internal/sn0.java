package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sn0 implements LensesComponent.Prefetcher {
    public final bl3 a;
    public final p05 b;
    public final hx c;
    public final r8 d;
    public final r8 e;
    public final cs1 f;
    public final nj1 g;
    public final a5 h;

    public sn0(bl3 bl3Var, p05 p05Var, hx hxVar, cs1 cs1Var, nj1 nj1Var, a5 a5Var) {
        ec6 ec6Var = ec6.a;
        a aVar = a.a;
        this.a = bl3Var;
        this.b = p05Var;
        this.c = hxVar;
        this.d = ec6Var;
        this.e = aVar;
        this.f = cs1Var;
        this.g = nj1Var;
        this.h = a5Var;
    }

    public static final void a(nj1 nj1Var) {
        vc0.j(nj1Var, "$compositeAttachment");
        fu0.a.a("DefaultLensPrefetcher", "Disposing prefetch run", new Object[0]);
        nj1Var.c();
    }

    public static final void b(LensesComponent.Lens lens, gc0 gc0Var) {
        vc0.j(lens, "$lens");
        vc0.j(gc0Var, "$attachment");
        fu0.a.a("DefaultLensPrefetcher", "Disposing prefetch status observer for: [" + lens + ']', new Object[0]);
        gc0Var.c();
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Prefetcher
    public final Closeable observe(final LensesComponent.Lens lens, Consumer consumer) {
        kw0 tb0Var;
        final gc0 gc0VarI;
        vc0.j(lens, "lens");
        vc0.j(consumer, "callback");
        String id = lens.getId();
        if (id == null) {
            tb0Var = sl0.a;
        } else {
            String string = id.toString();
            tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        }
        b56 b56Var = (b56) this.c.a(lens.getGroupId());
        if (!(tb0Var instanceof tb0) || b56Var == null) {
            gc0VarI = m16.INSTANCE;
        } else {
            gc0VarI = yl.a(b56Var, (tb0) tb0Var).z(new s16(this)).i(new lb6(consumer), oi4.e, oi4.c);
            this.g.a(gc0VarI);
        }
        vc0.i(gc0VarI, "override fun observe(len…dispose()\n        }\n    }");
        return new Closeable() { // from class: com.snap.camerakit.internal.qn0
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                sn0.b(lens, gc0VarI);
            }
        };
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Prefetcher
    public final Closeable run(List list, Consumer consumer) {
        Object dp2Var;
        Object tb0Var;
        vc0.j(list, "lenses");
        vc0.j(consumer, "callback");
        fu0.a.a("DefaultLensPrefetcher", "Running prefetch for [" + list.size() + "] lenses", new Object[0]);
        long jA = this.d.a(TimeUnit.MILLISECONDS);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String groupId = ((LensesComponent.Lens) obj).getGroupId();
            Object arrayList = linkedHashMap.get(groupId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(groupId, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String id = ((LensesComponent.Lens) it.next()).getId();
                if (id == null) {
                    tb0Var = sl0.a;
                } else {
                    String string = id.toString();
                    tb0Var = rn.l(string) ? sl0.a : new tb0(string);
                }
                if (!(tb0Var instanceof tb0)) {
                    tb0Var = null;
                }
                dp2Var = tb0Var instanceof tb0 ? (tb0) tb0Var : null;
                if (dp2Var != null) {
                    arrayList3.add(dp2Var);
                }
            }
            Set setR = wy4.r(arrayList3);
            b56 b56Var = (b56) this.c.a(str);
            dp2Var = b56Var != null ? new dp2(b56Var, setR) : null;
            if (dp2Var != null) {
                arrayList2.add(dp2Var);
            }
        }
        b56 b56VarA = eh4.a(arrayList2, this.h, false, 28);
        bl3 bl3Var = this.a;
        b56VarA.getClass();
        bl3Var.b = b56VarA;
        x54 x54Var = (x54) bl3Var.build();
        d70 d70VarG = b56VarA.a(eb5.a).t(e8.a).F(new j30(this)).g(1L);
        gc0 gc0VarB = x54Var.b();
        final nj1 nj1Var = new nj1(d70VarG.h(new hd0(this, jA, (jm2) gc0VarB, consumer), oi4.e, oi4.c), gc0VarB);
        this.g.a(nj1Var);
        return new Closeable() { // from class: com.snap.camerakit.internal.rn0
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                sn0.a(nj1Var);
            }
        };
    }
}
