package androidx.p000work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import o9.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class WorkManagerInitializer implements a<t0> {
    private static final String a = a0.i("WrkMgrInitializer");

    @Override // o9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public t0 create(Context context) {
        a0.e().a(a, "Initializing WorkManager with default configuration.");
        t0.l(context, new c.a().a());
        return t0.h(context);
    }

    @Override // o9.a
    public List<Class<? extends a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }
}
