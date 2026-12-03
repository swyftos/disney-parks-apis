package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0973p extends AbstractC0928j implements InterfaceC0952m {
    protected final List c;
    protected final List d;
    protected C1 e;

    private C0973p(C0973p c0973p) {
        super(c0973p.a);
        ArrayList arrayList = new ArrayList(c0973p.c.size());
        this.c = arrayList;
        arrayList.addAll(c0973p.c);
        ArrayList arrayList2 = new ArrayList(c0973p.d.size());
        this.d = arrayList2;
        arrayList2.addAll(c0973p.d);
        this.e = c0973p.e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        C1 c1A = this.e.a();
        for (int i = 0; i < this.c.size(); i++) {
            if (i < list.size()) {
                c1A.e((String) this.c.get(i), c1.b((InterfaceC0980q) list.get(i)));
            } else {
                c1A.e((String) this.c.get(i), InterfaceC0980q.N);
            }
        }
        for (InterfaceC0980q interfaceC0980q : this.d) {
            InterfaceC0980q interfaceC0980qB = c1A.b(interfaceC0980q);
            if (interfaceC0980qB instanceof r) {
                interfaceC0980qB = c1A.b(interfaceC0980q);
            }
            if (interfaceC0980qB instanceof C0912h) {
                return ((C0912h) interfaceC0980qB).c();
            }
        }
        return InterfaceC0980q.N;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j, com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q d() {
        return new C0973p(this);
    }

    public C0973p(String str, List list, List list2, C1 c1) {
        super(str);
        this.c = new ArrayList();
        this.e = c1;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.c.add(((InterfaceC0980q) it.next()).a());
            }
        }
        this.d = new ArrayList(list2);
    }
}
