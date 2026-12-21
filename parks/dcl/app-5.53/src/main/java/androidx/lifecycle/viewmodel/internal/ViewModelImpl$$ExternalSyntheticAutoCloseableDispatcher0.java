package androidx.lifecycle.viewmodel.internal;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final /* synthetic */ class ViewModelImpl$$ExternalSyntheticAutoCloseableDispatcher0 {
    public static /* synthetic */ void m(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
        } else if (obj instanceof ExecutorService) {
            ViewModelImpl$$ExternalSyntheticAutoCloseableForwarder1.m((ExecutorService) obj);
        } else {
            ViewModelImpl$$ExternalSyntheticThrowIAE2.m(obj);
        }
    }
}
