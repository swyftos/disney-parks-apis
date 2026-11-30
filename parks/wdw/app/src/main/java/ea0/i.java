package ea0;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
class i {
    private final Context a;
    private final na0.a b;
    private final na0.a c;

    @Inject
    i(Context context, na0.a aVar, na0.a aVar2) {
        this.a = context;
        this.b = aVar;
        this.c = aVar2;
    }

    h a(String str) {
        return h.a(this.a, this.b, this.c, str);
    }
}
