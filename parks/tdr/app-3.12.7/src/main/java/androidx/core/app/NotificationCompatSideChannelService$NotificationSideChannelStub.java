package androidx.core.app;

import android.app.Notification;
import android.os.Binder;
import android.os.RemoteException;
import android.support.v4.app.INotificationSideChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class NotificationCompatSideChannelService$NotificationSideChannelStub extends INotificationSideChannel.Stub {
    @Override // android.support.v4.app.INotificationSideChannel
    public void e3(String str) {
        Binder.getCallingUid();
        throw null;
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void l4(String str, int i10, String str2, Notification notification) throws RemoteException {
        Binder.getCallingUid();
        throw null;
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void s1(String str, int i10, String str2) throws RemoteException {
        Binder.getCallingUid();
        throw null;
    }
}
