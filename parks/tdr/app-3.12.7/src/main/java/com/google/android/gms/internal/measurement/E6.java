package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class E6 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f27086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f27087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ F6 f27088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E6(F6 f10, boolean z10, boolean z11) {
        super("log");
        this.f27088e = f10;
        this.f27086c = z10;
        this.f27087d = z11;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f A[LOOP:0: B:23:0x0085->B:25:0x008f, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        int i10;
        int i11;
        String strA;
        ArrayList arrayList;
        C2672d2.i("log", 1, list);
        if (list.size() == 1) {
            this.f27088e.f27118c.a(3, c10.b((InterfaceC2769q) list.get(0)).a(), Collections.EMPTY_LIST, this.f27086c, this.f27087d);
            return InterfaceC2769q.f27557N;
        }
        int iB = C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue());
        if (iB != 2) {
            i10 = 3;
            if (iB == 3) {
                i11 = 1;
            } else if (iB == 5) {
                i11 = 5;
            } else if (iB == 6) {
                i11 = 2;
            }
            strA = c10.b((InterfaceC2769q) list.get(1)).a();
            if (list.size() == 2) {
                this.f27088e.f27118c.a(i11, strA, Collections.EMPTY_LIST, this.f27086c, this.f27087d);
                return InterfaceC2769q.f27557N;
            }
            arrayList = new ArrayList();
            for (int i12 = 2; i12 < Math.min(list.size(), 5); i12++) {
                arrayList.add(c10.b((InterfaceC2769q) list.get(i12)).a());
            }
            this.f27088e.f27118c.a(i11, strA, arrayList, this.f27086c, this.f27087d);
            return InterfaceC2769q.f27557N;
        }
        i10 = 4;
        i11 = i10;
        strA = c10.b((InterfaceC2769q) list.get(1)).a();
        if (list.size() == 2) {
            this.f27088e.f27118c.a(i11, strA, Collections.EMPTY_LIST, this.f27086c, this.f27087d);
            return InterfaceC2769q.f27557N;
        }
        arrayList = new ArrayList();
        while (i12 < Math.min(list.size(), 5)) {
            arrayList.add(c10.b((InterfaceC2769q) list.get(i12)).a());
        }
        this.f27088e.f27118c.a(i11, strA, arrayList, this.f27086c, this.f27087d);
        return InterfaceC2769q.f27557N;
    }
}
