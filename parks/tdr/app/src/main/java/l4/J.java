package L4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J implements F {
    final List a;

    public J(Context context, I i) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (i.c()) {
            arrayList.add(new S(context, i));
        }
    }
}
