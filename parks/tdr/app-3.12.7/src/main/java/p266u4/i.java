package p266u4;

import android.util.Log;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class i extends FutureTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f55023a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(j jVar, Runnable runnable, Object obj) {
        super(runnable, obj);
        this.f55023a = jVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f55023a.f55024a.f55032f;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        } else if (Log.isLoggable("GAv4", 6)) {
            String strValueOf = String.valueOf(th);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
            sb2.append("MeasurementExecutor: job failed with ");
            sb2.append(strValueOf);
            Log.e("GAv4", sb2.toString());
        }
        super.setException(th);
    }
}
