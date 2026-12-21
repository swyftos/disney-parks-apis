package androidx.test.core.app;

import android.app.Activity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final /* synthetic */ class InstrumentationActivityInvoker$$Lambda$0 implements Runnable {
    private final Activity arg$1;

    private InstrumentationActivityInvoker$$Lambda$0(Activity activity) {
        this.arg$1 = activity;
    }

    static Runnable get$Lambda(Activity activity) {
        return new InstrumentationActivityInvoker$$Lambda$0(activity);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.arg$1.recreate();
    }
}
