package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.CombinedLensDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class we implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ sv0 e;

    public we(gb2 gb2Var, sv0 sv0Var) {
        this.d = gb2Var;
        this.e = sv0Var;
        gb2Var.getClass();
        this.b = ec6.a;
        this.c = gb2Var.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        return d(obj);
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return this.d.i ? wj3.m(y7.a) : wj3.o(new px3(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ba  */
    public final Object d(Object obj) {
        RandomAccess randomAccess;
        gb2 gb2Var = this.d;
        RandomAccess randomAccess2 = y7.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            randomAccess = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            LinkedHashMap linkedHashMap = (LinkedHashMap) ((y56) obj).b;
            ArrayList<st1> arrayList = new ArrayList(linkedHashMap.size());
            CombinedLensDescriptor.Builder builderNewBuilder = CombinedLensDescriptor.newBuilder();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                st1 st1Var = (st1) entry.getKey();
                k1 k1Var = (k1) entry.getValue();
                gr grVar = k1Var.a;
                String strA = grVar instanceof gw4 ? zb1.a((gw4) grVar) : grVar instanceof bq5 ? ((bq5) grVar).a() : null;
                if (strA != null) {
                    st1 st1Var2 = (st1) (arrayList.isEmpty() ? null : arrayList.get(arrayList.size() - 1));
                    if (st1Var2 != null && st1Var2.g != st1Var.g) {
                        throw new IllegalArgumentException(("All requests must have same `applicationStrategy` value! " + st1Var2 + " and " + st1Var + " are different!").toString());
                    }
                    arrayList.add(st1Var);
                    sv0 sv0Var = this.e;
                    vc0.i(builderNewBuilder, "combinedLensesBuilder");
                    sv0Var.b(builderNewBuilder, st1Var, k1Var.b, strA);
                }
            }
            if (arrayList.isEmpty()) {
                fu0.a.a("DefaultFilterApplicator", "Ignoring filters application - no suitable filters passed!", new Object[0]);
                randomAccess = y7.a;
            } else {
                sv0 sv0Var2 = this.e;
                HashSet hashSet = new HashSet(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    hashSet.add(((st1) it.next()).a.a);
                }
                ReentrantLock reentrantLock = sv0Var2.g;
                reentrantLock.lock();
                try {
                    sv0Var2.h = hashSet;
                    reentrantLock.unlock();
                    r90 r90Var = fu0.a;
                    r90Var.a("DefaultFilterApplicator", arrayList.size() + " of " + linkedHashMap.size() + " filters will be applied", new Object[0]);
                    yc5 yc5Var = this.e.f;
                    long jA2 = a.a.a(TimeUnit.MILLISECONDS);
                    this.e.getClass();
                    yc5Var.a(new ca(arrayList, ec6.a.a(TimeUnit.NANOSECONDS), jA2));
                    CombinedLensDescriptor combinedLensDescriptorBuild = builderNewBuilder.build();
                    r90Var.a("DefaultFilterApplicator", "Apply requests: " + arrayList, new Object[0]);
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((st1) it2.next()).g == t95.WAIT_UNTIL_LOADED) {
                                    lSCoreManagerWrapper.applyLensesWhenLoaded(combinedLensDescriptorBuild);
                                }
                            } else if (((st1) wy4.o(arrayList)).g == t95.ASYNC) {
                                lSCoreManagerWrapper.applyLensesAsync(combinedLensDescriptorBuild);
                            } else {
                                lSCoreManagerWrapper.applyLenses(combinedLensDescriptorBuild);
                            }
                        }
                    } else if (((st1) wy4.o(arrayList)).g == t95.ASYNC) {
                        lSCoreManagerWrapper.applyLensesAsync(combinedLensDescriptorBuild);
                    } else {
                        lSCoreManagerWrapper.applyLenses(combinedLensDescriptorBuild);
                    }
                    for (st1 st1Var3 : arrayList) {
                        float[] fArr = st1Var3.j.a;
                        if (fArr != null) {
                            lSCoreManagerWrapper.setLensShape(st1Var3.a.a, fArr);
                        }
                    }
                    a75 a75Var = this.e.e;
                    Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
                    vc0.i(setEntrySet, "responses.entries");
                    int iA = i45.a(setEntrySet.size());
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                    for (Map.Entry entry2 : setEntrySet) {
                        vc0.i(entry2, "(key, value)");
                        st1 st1Var4 = (st1) entry2.getKey();
                        k1 k1Var2 = (k1) entry2.getValue();
                        String str = st1Var4.a.a;
                        Set setSingleton = Collections.singleton(k1Var2);
                        vc0.i(setSingleton, "singleton(element)");
                        linkedHashMap2.put(str, setSingleton);
                    }
                    a75Var.getClass();
                    if (!linkedHashMap2.isEmpty()) {
                        synchronized (a75Var) {
                            try {
                                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                                    String str2 = (String) entry3.getKey();
                                    Set set = (Set) entry3.getValue();
                                    if (!set.isEmpty()) {
                                        Set set2 = (Set) a75Var.a.get(str2);
                                        a75Var.a.put(str2, set2 != null ? bu5.b(set2, set) : wy4.r(set));
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    randomAccess = arrayList;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }
        if (randomAccess != null) {
            randomAccess2 = randomAccess;
        }
        if (!zIsEmpty) {
            long jA3 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it3 = this.a.iterator();
            while (it3.hasNext()) {
                ((ai0) it3.next()).c(jA3);
            }
        }
        return randomAccess2;
    }

    public final String toString() {
        return "Operation[name: DefaultFilterApplicator#applyFilters, defaultValue: " + y7.a + ", trace: true]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new pk4(this)).v0(new m45(j, timeUnit, this));
    }
}
