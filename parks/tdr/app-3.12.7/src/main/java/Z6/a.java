package Z6;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import p022b7.g;

/* JADX INFO: compiled from: AndroidInjection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a {
    public static void a(Activity activity) {
        g.c(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof b)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), b.class.getCanonicalName()));
        }
        b(activity, (b) application);
    }

    private static void b(Object obj, b bVar) {
        dagger.android.a<Object> aVarF = bVar.f();
        g.d(aVarF, "%s.androidInjector() returned null", bVar.getClass());
        aVarF.a(obj);
    }
}
