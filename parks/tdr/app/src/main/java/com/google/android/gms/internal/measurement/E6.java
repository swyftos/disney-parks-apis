package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class E6 extends AbstractC0928j {
    final boolean c;
    final boolean d;
    final /* synthetic */ F6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E6(F6 f9, boolean z, boolean z2) {
        super("log");
        this.e = f9;
        this.c = z;
        this.d = z2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f A[LOOP:0: B:23:0x0085->B:25:0x008f, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        int i;
        int i2;
        String strA;
        ArrayList arrayList;
        C0883d2.i("log", 1, list);
        if (list.size() == 1) {
            this.e.c.a(3, c1.b((InterfaceC0980q) list.get(0)).a(), Collections.EMPTY_LIST, this.c, this.d);
            return InterfaceC0980q.N;
        }
        int iB = C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue());
        if (iB != 2) {
            i = 3;
            if (iB == 3) {
                i2 = 1;
            } else if (iB == 5) {
                i2 = 5;
            } else if (iB == 6) {
                i2 = 2;
            }
            strA = c1.b((InterfaceC0980q) list.get(1)).a();
            if (list.size() == 2) {
                this.e.c.a(i2, strA, Collections.EMPTY_LIST, this.c, this.d);
                return InterfaceC0980q.N;
            }
            arrayList = new ArrayList();
            for (int i3 = 2; i3 < Math.min(list.size(), 5); i3++) {
                arrayList.add(c1.b((InterfaceC0980q) list.get(i3)).a());
            }
            this.e.c.a(i2, strA, arrayList, this.c, this.d);
            return InterfaceC0980q.N;
        }
        i = 4;
        i2 = i;
        strA = c1.b((InterfaceC0980q) list.get(1)).a();
        if (list.size() == 2) {
            this.e.c.a(i2, strA, Collections.EMPTY_LIST, this.c, this.d);
            return InterfaceC0980q.N;
        }
        arrayList = new ArrayList();
        while (i3 < Math.min(list.size(), 5)) {
            arrayList.add(c1.b((InterfaceC0980q) list.get(i3)).a());
        }
        this.e.c.a(i2, strA, arrayList, this.c, this.d);
        return InterfaceC0980q.N;
    }
}
