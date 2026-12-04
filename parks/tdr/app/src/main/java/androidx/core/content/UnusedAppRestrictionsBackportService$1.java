package androidx.core.content;

import android.os.RemoteException;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class UnusedAppRestrictionsBackportService$1 extends IUnusedAppRestrictionsBackportService.Stub {
    @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService
    public void h3(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) throws RemoteException {
        if (iUnusedAppRestrictionsBackportCallback == null) {
            return;
        }
        new e(iUnusedAppRestrictionsBackportCallback);
        throw null;
    }
}
