package yj;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class em {
    public final bj.d a;

    public em(Application application) {
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        this.a = ni.a.INSTANCE.c(application).getPreferencesStore();
    }
}
