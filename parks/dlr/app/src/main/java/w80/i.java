package w80;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
class i {
    private final Context a;
    private final f90.a b;
    private final f90.a c;

    @Inject
    i(Context context, f90.a aVar, f90.a aVar2) {
        this.a = context;
        this.b = aVar;
        this.c = aVar2;
    }

    h a(String str) {
        return h.a(this.a, this.b, this.c, str);
    }
}
