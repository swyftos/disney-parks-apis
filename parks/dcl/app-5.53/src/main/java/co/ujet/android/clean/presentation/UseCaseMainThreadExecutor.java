package co.ujet.android.clean.presentation;

import android.os.Handler;
import android.os.Looper;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseScheduler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UseCaseMainThreadExecutor implements UseCaseScheduler {
    public final Handler a = new Handler(Looper.getMainLooper());

    @Override // co.ujet.android.clean.domain.UseCaseScheduler
    public final void a(final UseCase.ResponseValue responseValue, final UseCase.UseCaseCallback useCaseCallback) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            useCaseCallback.a(responseValue);
        } else {
            this.a.post(new Runnable() { // from class: co.ujet.android.clean.presentation.UseCaseMainThreadExecutor.2
                @Override // java.lang.Runnable
                public final void run() {
                    useCaseCallback.a(responseValue);
                }
            });
        }
    }

    @Override // co.ujet.android.clean.domain.UseCaseScheduler
    public final void execute(final Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.a.post(new Runnable() { // from class: co.ujet.android.clean.presentation.UseCaseMainThreadExecutor.1
                @Override // java.lang.Runnable
                public final void run() {
                    runnable.run();
                }
            });
        }
    }

    @Override // co.ujet.android.clean.domain.UseCaseScheduler
    public final void a(final UseCase.UseCaseCallback useCaseCallback) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            useCaseCallback.onError();
        } else {
            this.a.post(new Runnable() { // from class: co.ujet.android.clean.presentation.UseCaseMainThreadExecutor.3
                @Override // java.lang.Runnable
                public final void run() {
                    useCaseCallback.onError();
                }
            });
        }
    }
}
