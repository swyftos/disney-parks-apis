package com.go.disney.disneycruise.util;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RefreshSchedulerLiveData extends LiveData<Boolean> {
    private final Handler handler;
    private final Runnable runnable;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        setValue(Boolean.TRUE);
    }

    @Deprecated
    public RefreshSchedulerLiveData() {
        this(new Handler(Looper.getMainLooper()));
    }

    @Inject
    public RefreshSchedulerLiveData(@Named("mainHandler") Handler handler) {
        this.runnable = new Runnable() { // from class: com.go.disney.disneycruise.util.RefreshSchedulerLiveData$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0();
            }
        };
        this.handler = handler;
    }

    public void refreshNow() {
        refreshDelayed(0L);
    }

    public void refreshDelayed(long j) {
        cancel();
        this.handler.postDelayed(this.runnable, j);
    }

    public void cancel() {
        this.handler.removeCallbacks(this.runnable);
    }

    protected void onActive() {
        refreshNow();
    }

    protected void onInactive() {
        cancel();
    }
}
