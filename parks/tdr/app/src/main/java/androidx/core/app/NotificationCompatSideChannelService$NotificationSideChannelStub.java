package androidx.core.app;

import android.app.Notification;
import android.os.Binder;
import android.os.RemoteException;
import android.support.v4.app.INotificationSideChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class NotificationCompatSideChannelService$NotificationSideChannelStub extends INotificationSideChannel.Stub {
    @Override // android.support.v4.app.INotificationSideChannel
    public void f3(String str) {
        Binder.getCallingUid();
        throw null;
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void m4(String str, int i5, String str2, Notification notification) throws RemoteException {
        Binder.getCallingUid();
        throw null;
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void t1(String str, int i5, String str2) throws RemoteException {
        Binder.getCallingUid();
        throw null;
    }
}
