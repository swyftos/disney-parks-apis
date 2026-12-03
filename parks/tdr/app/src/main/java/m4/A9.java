package M4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A9 implements InterfaceC0492x9 {
    final List a;

    public A9(Context context, AbstractC0514z9 abstractC0514z9) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (abstractC0514z9.c()) {
            arrayList.add(new P9(context, abstractC0514z9));
        }
    }

    @Override // M4.InterfaceC0492x9
    public final void a(InterfaceC0481w9 interfaceC0481w9) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0492x9) it.next()).a(interfaceC0481w9);
        }
    }
}
