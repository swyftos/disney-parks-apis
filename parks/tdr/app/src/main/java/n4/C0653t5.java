package N4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: N4.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0653t5 implements InterfaceC0633q5 {
    final List a;

    public C0653t5(Context context, AbstractC0646s5 abstractC0646s5) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (abstractC0646s5.c()) {
            arrayList.add(new D5(context, abstractC0646s5));
        }
    }

    @Override // N4.InterfaceC0633q5
    public final void a(InterfaceC0626p5 interfaceC0626p5) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0633q5) it.next()).a(interfaceC0626p5);
        }
    }
}
