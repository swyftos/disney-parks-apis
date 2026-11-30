package ak;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class we {

    @NotNull
    public final dj.d a;

    public we(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        this.a = pi.a.INSTANCE.c(application).getPreferencesStore();
    }
}
