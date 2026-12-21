package L4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A9 implements InterfaceC1390x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f5367a;

    public A9(Context context, AbstractC1412z9 abstractC1412z9) {
        ArrayList arrayList = new ArrayList();
        this.f5367a = arrayList;
        if (abstractC1412z9.c()) {
            arrayList.add(new P9(context, abstractC1412z9));
        }
    }

    @Override // L4.InterfaceC1390x9
    public final void a(InterfaceC1379w9 interfaceC1379w9) {
        Iterator it = this.f5367a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1390x9) it.next()).a(interfaceC1379w9);
        }
    }
}
