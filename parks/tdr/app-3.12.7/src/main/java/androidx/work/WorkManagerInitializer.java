package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p030c2.l;
import p030c2.v;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class WorkManagerInitializer implements U1.a<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22256a = l.f("WrkMgrInitializer");

    @Override // U1.a
    public List<Class<? extends U1.a<?>>> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // U1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(Context context) {
        l.c().a(f22256a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        v.i(context, new a.b().a());
        return v.g(context);
    }
}
