package androidx.p000work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import v9.a;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class WorkManagerInitializer implements a<t0> {
    private static final String a = a0.i("WrkMgrInitializer");

    @Override // v9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public t0 create(Context context) {
        a0.e().a(a, "Initializing WorkManager with default configuration.");
        t0.o(context, new c.a().a());
        return t0.j(context);
    }

    @Override // v9.a
    public List<Class<? extends a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }
}
