package K4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f4507a;

    public J(Context context, I i10) {
        ArrayList arrayList = new ArrayList();
        this.f4507a = arrayList;
        if (i10.c()) {
            arrayList.add(new S(context, i10));
        }
    }
}
