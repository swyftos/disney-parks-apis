package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2762p extends AbstractC2717j implements InterfaceC2741m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final List f27549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List f27550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected C1 f27551e;

    private C2762p(C2762p c2762p) {
        super(c2762p.f27479a);
        ArrayList arrayList = new ArrayList(c2762p.f27549c.size());
        this.f27549c = arrayList;
        arrayList.addAll(c2762p.f27549c);
        ArrayList arrayList2 = new ArrayList(c2762p.f27550d.size());
        this.f27550d = arrayList2;
        arrayList2.addAll(c2762p.f27550d);
        this.f27551e = c2762p.f27551e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        C1 c1A = this.f27551e.a();
        for (int i10 = 0; i10 < this.f27549c.size(); i10++) {
            if (i10 < list.size()) {
                c1A.e((String) this.f27549c.get(i10), c10.b((InterfaceC2769q) list.get(i10)));
            } else {
                c1A.e((String) this.f27549c.get(i10), InterfaceC2769q.f27557N);
            }
        }
        for (InterfaceC2769q interfaceC2769q : this.f27550d) {
            InterfaceC2769q interfaceC2769qB = c1A.b(interfaceC2769q);
            if (interfaceC2769qB instanceof r) {
                interfaceC2769qB = c1A.b(interfaceC2769q);
            }
            if (interfaceC2769qB instanceof C2701h) {
                return ((C2701h) interfaceC2769qB).c();
            }
        }
        return InterfaceC2769q.f27557N;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j, com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        return new C2762p(this);
    }

    public C2762p(String str, List list, List list2, C1 c10) {
        super(str);
        this.f27549c = new ArrayList();
        this.f27551e = c10;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f27549c.add(((InterfaceC2769q) it.next()).a());
            }
        }
        this.f27550d = new ArrayList(list2);
    }
}
