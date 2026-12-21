package co.ujet.android.clean.presentation;

import android.os.Handler;
import android.os.Looper;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseScheduler;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UseCaseThreadPoolScheduler implements UseCaseScheduler {
    public final Handler a;
    public final ThreadPoolExecutor b;

    public UseCaseThreadPoolScheduler() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 8, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(4));
        this.a = new Handler(Looper.getMainLooper());
        this.b = threadPoolExecutor;
    }

    @Override // co.ujet.android.clean.domain.UseCaseScheduler
    public final void execute(Runnable runnable) {
        this.b.execute(runnable);
    }

    @Override // co.ujet.android.clean.domain.UseCaseScheduler
    public final void a(final UseCase.ResponseValue responseValue, final UseCase.UseCaseCallback useCaseCallback) {
        this.a.post(new Runnable() { // from class: co.ujet.android.clean.presentation.UseCaseThreadPoolScheduler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                useCaseCallback.a(responseValue);
            }
        });
    }

    @Override // co.ujet.android.clean.domain.UseCaseScheduler
    public final void a(final UseCase.UseCaseCallback useCaseCallback) {
        this.a.post(new Runnable() { // from class: co.ujet.android.clean.presentation.UseCaseThreadPoolScheduler$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                useCaseCallback.onError();
            }
        });
    }
}
