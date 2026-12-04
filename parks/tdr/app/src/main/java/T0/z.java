package T0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final /* synthetic */ class z implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f4285a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f4285a.post(runnable);
    }
}
