package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p019d2.l;
import p019d2.v;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class WorkManagerInitializer implements V1.a<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12904a = l.f("WrkMgrInitializer");

    @Override // V1.a
    public List<Class<? extends V1.a<?>>> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // V1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(Context context) {
        l.c().a(f12904a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        v.i(context, new a.b().a());
        return v.g(context);
    }
}
