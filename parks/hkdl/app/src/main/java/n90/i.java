package n90;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class i {
    private final Context a;
    private final w90.a b;
    private final w90.a c;

    @Inject
    i(Context context, w90.a aVar, w90.a aVar2) {
        this.a = context;
        this.b = aVar;
        this.c = aVar2;
    }

    h a(String str) {
        return h.a(this.a, this.b, this.c, str);
    }
}
