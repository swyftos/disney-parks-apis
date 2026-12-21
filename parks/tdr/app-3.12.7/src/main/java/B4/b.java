package B4;

import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f733b = Executors.defaultThreadFactory();

    public b(String str) {
        C2608m.m(str, "Name must not be null");
        this.f732a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f733b.newThread(new c(runnable, 0));
        threadNewThread.setName(this.f732a);
        return threadNewThread;
    }
}
