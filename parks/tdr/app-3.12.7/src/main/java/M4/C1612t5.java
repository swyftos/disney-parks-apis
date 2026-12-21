package M4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: M4.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1612t5 implements InterfaceC1592q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f8514a;

    public C1612t5(Context context, AbstractC1605s5 abstractC1605s5) {
        ArrayList arrayList = new ArrayList();
        this.f8514a = arrayList;
        if (abstractC1605s5.c()) {
            arrayList.add(new D5(context, abstractC1605s5));
        }
    }

    @Override // M4.InterfaceC1592q5
    public final void a(InterfaceC1585p5 interfaceC1585p5) {
        Iterator it = this.f8514a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1592q5) it.next()).a(interfaceC1585p5);
        }
    }
}
