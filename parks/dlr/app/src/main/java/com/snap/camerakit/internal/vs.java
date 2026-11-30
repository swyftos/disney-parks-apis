package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vs implements mo2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ d85 c;
    public final /* synthetic */ an2 d;
    public final /* synthetic */ l2 e;
    public final /* synthetic */ oj5 f;

    public vs(long j, ArrayList arrayList, d85 d85Var, an2 an2Var, l2 l2Var, oj5 oj5Var) {
        this.a = j;
        this.b = arrayList;
        this.c = d85Var;
        this.d = an2Var;
        this.e = l2Var;
        this.f = oj5Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) throws InterruptedException, IOException {
        Object next;
        Iterable iterable = (Iterable) obj;
        vc0.j(iterable, "unPublishedEvents");
        long jNanoTime = System.nanoTime() - this.a;
        List listM = wy4.m(iterable);
        List listQ = wy4.q(this.b, listM);
        HashSet hashSet = (HashSet) wy4.k(listQ, new HashSet(i45.a(listQ.size())));
        if (!listM.isEmpty()) {
            fu0.a.f("EventAggregator", "Unpublished [" + this.c.a + "] events: [" + listM.size() + ']', new Object[0]);
        }
        fu0.a.e("EventAggregator", "Published [" + this.c.a + "] events: [" + hashSet.size() + "] in [" + TimeUnit.NANOSECONDS.toMillis(jNanoTime) + "ms]", new Object[0]);
        an2 an2Var = this.d;
        List list = this.e.a;
        vc0.j(list, "<this>");
        ArrayList arrayList = new ArrayList(list);
        arrayList.add("remove");
        e32 e32VarA = an2Var.a(new l2(arrayList));
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = e32VarA.a.iterator();
            while (((tn2) it).a.hasNext()) {
                try {
                    next = ((tn2) it).next();
                } catch (IOException e) {
                    fu0.a.b("EventAggregator", e, "Failure while reading event to remove, ignoring it", new Object[0]);
                    next = null;
                }
                ((tn2) it).a.remove();
                if (next != null && !hashSet.contains(next)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                try {
                    e32VarA.a.a(it2.next());
                } catch (IOException e2) {
                    fu0.a.b("EventAggregator", e2, "Failure while adding unpublished event back to the queue", new Object[0]);
                }
            }
            e32VarA.c.close();
            ((bs3) this.f).a(u92.a);
        } catch (Throwable th) {
            e32VarA.c.close();
            throw th;
        }
    }
}
