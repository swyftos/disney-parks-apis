package androidx.core.content;

import android.os.RemoteException;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class UnusedAppRestrictionsBackportService$1 extends IUnusedAppRestrictionsBackportService.Stub {
    @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService
    public void g3(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) throws RemoteException {
        if (iUnusedAppRestrictionsBackportCallback == null) {
            return;
        }
        new e(iUnusedAppRestrictionsBackportCallback);
        throw null;
    }
}
